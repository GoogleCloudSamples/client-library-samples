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

// [START apphub_v1_apphub_services_list]
'use strict';

const {AppHubClient} = require('@google-cloud/apphub');
const {status} = require('@grpc/grpc-js');

const client = new AppHubClient();

/**
 * Lists services in an App Hub application.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the App Hub application.
 * @param {string} locationId - The Google Cloud location (region or global) where the App Hub application is located (for example, 'us-central1' or 'global').
 * @param {string} applicationId - The caller-chosen identifier of the Application whose services are to be listed (for example, 'example-application-id').
 */
async function listServices(projectId, locationId, applicationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/applications/${applicationId}`;
    const [services] = await client.listServices({parent});

    console.log(`Found ${services.length} service(s) in application ${applicationId}.`);
    for (const service of services) {
      console.log(`Service: ${service.name}`);
      console.log(`Display Name: ${service.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Application not found (projectId=${projectId}, locationId=${locationId}, applicationId=${applicationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, applicationId=${applicationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, applicationId=${applicationId}): ${err.message}`);
    } else {
      console.error(`error: API error encountered (projectId=${projectId}, locationId=${locationId}, applicationId=${applicationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listServices };
// [END apphub_v1_apphub_services_list]