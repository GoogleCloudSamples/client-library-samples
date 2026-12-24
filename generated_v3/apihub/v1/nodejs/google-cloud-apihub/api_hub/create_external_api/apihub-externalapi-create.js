/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START apihub_v1_apihub_externalapi_create]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an external API in Google Cloud API Hub.
 *
 * @param {string} projectId - Google Cloud project ID where API Hub is provisioned.
 * @param {string} locationId - Google Cloud location where the API Hub instance resides.
 * @param {string} externalApiId - Caller-chosen ID for the external API resource.
 */
async function createExternalApi(projectId, locationId, externalApiId) {
  const client = new ApiHubClient();

  const parent = `projects/${projectId}/locations/${locationId}`;
  const externalApi = {
    displayName: 'Partner Payment API',
    description: 'External API endpoint for partner payments',
    endpoints: ['https://api.partner.example.com/v1'],
    paths: ['/payments', '/refunds'],
  };

  try {
    const [response] = await client.createExternalApi({
      parent,
      externalApiId,
      externalApi,
    });

    console.log(`Created external API: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`External API already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Failed precondition: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${err.message}`);
    } else if (err.code) {
      console.error(`API Hub request failed with status code ${err.code}: ${err.message}`);
    } else {
      console.error(`Non-API error encountered: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createExternalApi };
// [END apihub_v1_apihub_externalapi_create]