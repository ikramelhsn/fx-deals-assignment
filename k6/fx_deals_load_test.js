import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  // Simple load: 10 virtual users for 10 seconds
  vus: 10,
  duration: '10s',
};

const BASE_URL = 'http://localhost:8080';

export default function () {
  // Use a unique id each time to avoid duplicate key errors
  const uniqueId1 = `K6-${Date.now()}-${Math.random()}`;
  const uniqueId2 = `K6-${Date.now()}-${Math.random()}-2`;

  const payload = JSON.stringify([
    {
      dealUniqueId: uniqueId1,
      fromCurrencyIsoCode: 'EUR',
      toCurrencyIsoCode: 'USD',
      dealTimestamp: '2025-01-01T10:00:00',
      dealAmount: 1000
    },
    {
      dealUniqueId: uniqueId2,
      fromCurrencyIsoCode: 'GBP',
      toCurrencyIsoCode: 'USD',
      dealTimestamp: '2025-01-01T10:05:00',
      dealAmount: 2000
    }
  ]);

  const headers = { 'Content-Type': 'application/json' };

  const res = http.post(`${BASE_URL}/api/deals/import`, payload, { headers });

  // Basic checks
  check(res, {
    'status is 200': (r) => r.status === 200,
  });

  // Small pause between iterations
  sleep(1);
}
