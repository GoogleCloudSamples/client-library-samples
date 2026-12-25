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

// [START servicedirectory_v1beta1_registrationservice_service_update]
'use strict';

const {v1beta1} = require('@google-cloud/service-directory');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.RegistrationServiceClient();

/**
 * Updates an existing Service Directory service.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Service Directory namespace (for example, 'us-central1').
 * @param {string} namespaceId - The ID of the existing Service Directory namespace (1-63 characters matching RFC 1035).
 * @param {string} serviceId - The ID of the Service Directory service to update (1-63 characters matching RFC 1035).
 */
async function updateService(projectId, locationId, namespaceId, serviceId) {
  try {
    const service = {
      name: client.servicePath(projectId, locationId, namespaceId, serviceId),
      metadata: {
        env: 'staging',
      },
    };
    const updateMask = {
      paths: ['metadata'],
    };

    const [response] = await client.updateService({
      service,
      updateMask,
    });

    console.log(`Updated service: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Service not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Error updating service: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateService };
// [END servicedirectory_v1beta1_registrationservice_service_update]