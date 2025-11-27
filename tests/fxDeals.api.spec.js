import { test, expect } from '@playwright/test';

const BASE_URL = 'http://localhost:8080';

test.describe('FX Deals API', () => {

  test('should import a list of FX deals successfully', async ({ request }) => {
    const uniqueId1 = `PW-${Date.now()}-1`;
    const uniqueId2 = `PW-${Date.now()}-2`;

    const response = await request.post(`${BASE_URL}/api/deals/import`, {
      headers: { 'Content-Type': 'application/json' },
      data: [
        {
          dealUniqueId: uniqueId1,
          fromCurrencyIsoCode: 'USD',
          toCurrencyIsoCode: 'EUR',
          dealTimestamp: '2025-01-01T12:00:00',
          dealAmount: 1000
        },
        {
          dealUniqueId: uniqueId2,
          fromCurrencyIsoCode: 'GBP',
          toCurrencyIsoCode: 'USD',
          dealTimestamp: '2025-01-01T13:00:00',
          dealAmount: 2000
        }
      ]
    });

    // basic assertions only
    expect(response.status()).toBe(200);
    await response.json(); // ensure it returns valid JSON
  });

  test('should return an error for invalid payload (missing required field)', async ({ request }) => {
    const response = await request.post(`${BASE_URL}/api/deals/import`, {
      headers: { 'Content-Type': 'application/json' },
      data: [
        {
          // missing dealUniqueId on purpose
          fromCurrencyIsoCode: 'USD',
          toCurrencyIsoCode: 'EUR',
          dealTimestamp: '2025-01-01T12:00:00',
          dealAmount: 1000
        }
      ]
    });

    // Here we return 400 on validation error:
    expect(response.status()).toBe(400);
  });

test('should skip duplicate deals and not crash', async ({ request }) => {
  const duplicatedId = `PW-DUP-${Date.now()}`;

  const response = await request.post(`${BASE_URL}/api/deals/import`, {
    headers: { 'Content-Type': 'application/json' },
    data: [
      {
        dealUniqueId: duplicatedId,
        fromCurrencyIsoCode: 'USD',
        toCurrencyIsoCode: 'EUR',
        dealTimestamp: '2025-01-01T12:00:00',
        dealAmount: 1000
      },
      {
        dealUniqueId: duplicatedId,
        fromCurrencyIsoCode: 'USD',
        toCurrencyIsoCode: 'EUR',
        dealTimestamp: '2025-01-01T12:05:00',
        dealAmount: 2000
      }
    ]
  });

  // API must not crash
  expect(response.status()).toBe(200);

  // API must return valid JSON
  await response.json();

});


});
