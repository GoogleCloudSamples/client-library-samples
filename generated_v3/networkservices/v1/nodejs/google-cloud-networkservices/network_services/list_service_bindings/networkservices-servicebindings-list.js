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

// [START networkservices_v1_networkservices_servicebindings_list]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the listServiceBindings method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region or location (for example, 'global' or 'us-central1').
 */
async function listServiceBindings(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [serviceBindings] = await client.listServiceBindings(request);
    console.log(`Retrieved ${serviceBindings.length} service binding(s):`);
    for (const serviceBinding of serviceBindings) {
      console.log(`Service Binding: ${serviceBinding.name}`);
      console.log(`Service: ${serviceBinding.service}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Location or resource not found for project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error code ${err.code} for project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list service bindings for project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listServiceBindings };
// [END networkservices_v1_networkservices_servicebindings_list]