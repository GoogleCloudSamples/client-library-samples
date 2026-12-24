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

// [START servicedirectory_v1_registrationservice_service_get]
'use strict';

const {RegistrationServiceClient} = require('@google-cloud/service-directory');

const client = new RegistrationServiceClient();

/**
 * Retrieves a Service Directory service by resource ID.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} namespaceId - The Resource ID of the Service Directory namespace.
 * @param {string} serviceId - The Resource ID of the Service Directory service to retrieve.
 */
async function getService(projectId, locationId, namespaceId, serviceId) {
  const name = client.servicePath(projectId, locationId, namespaceId, serviceId);

  try {
    const [service] = await client.getService({
      name,
    });

    console.log(`Retrieved service: ${service.name}`);
    if (service.uid) {
      console.log(`UID: ${service.uid}`);
    }
    if (service.annotations) {
      console.log('Annotations:');
      for (const [key, value] of Object.entries(service.annotations)) {
        console.log(`  ${key}: ${value}`);
      }
    }
  } catch (err) {
    console.error(
      `error: getService failed for project=${projectId}, location=${locationId}, namespace=${namespaceId}, service=${serviceId}, code=${err.code}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getService };
// [END servicedirectory_v1_registrationservice_service_get]