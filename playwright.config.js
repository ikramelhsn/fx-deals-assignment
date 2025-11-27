// @ts-check
const { defineConfig } = require('@playwright/test');

module.exports = defineConfig({
  testDir: './tests',        // all tests will be under /tests
  use: {
    baseURL: 'http://localhost:8080',  // our Spring Boot API
  },
});
