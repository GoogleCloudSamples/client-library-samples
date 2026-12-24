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

'use strict';

// [START monitoring_v3_servicemonitoringservice_service_get]

const {ServiceMonitoringServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new ServiceMonitoringServiceClient();

/**
 * Retrieves a service by its resource name.
 *
 * @param {string} serviceId - The identifier of the Service to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getService(serviceId, projectId) {
  try {
    const name = `projects/${projectId}/services/${serviceId}`;
    const request = {
      name,
    };

    const [response] = await client.getService(request);

    console.log(`Service name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetService request failed for service ${serviceId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_servicemonitoringservice_service_get]

module.exports = { getService };