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

// [START networkservices_v1beta1_depservice_lbrouteextension_get]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Use the getLbRouteExtension method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region where the route extension is hosted (for example, 'global' or 'us-central1').
 * @param {string} lbRouteExtensionId - The user-provided identifier of the LbRouteExtension to retrieve.
 */
async function getLbRouteExtension(projectId, locationId, lbRouteExtensionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lbRouteExtensions/${lbRouteExtensionId}`;
    const [response] = await client.getLbRouteExtension({name});

    console.log(`Retrieved LB Route Extension: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: GetLbRouteExtension request failed for route extension ${lbRouteExtensionId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1beta1_depservice_lbrouteextension_get]

module.exports = { getLbRouteExtension };