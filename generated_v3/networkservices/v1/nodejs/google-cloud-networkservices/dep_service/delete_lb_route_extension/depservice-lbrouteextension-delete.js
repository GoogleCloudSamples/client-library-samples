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

// [START networkservices_v1_depservice_lbrouteextension_delete]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Use the deleteLbRouteExtension method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} lbRouteExtensionId - The caller-chosen identifier of the LbRouteExtension to delete (for example, 'custom-route-ext').
 */
async function deleteLbRouteExtension(projectId, locationId, lbRouteExtensionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lbRouteExtensions/${lbRouteExtensionId}`;

    const [operation] = await client.deleteLbRouteExtension({
      name,
    });

    // Wait for the long-running operation to complete.
    await operation.promise();

    console.log(`Deleted LbRouteExtension: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteLbRouteExtension request failed for route extension ${lbRouteExtensionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_depservice_lbrouteextension_delete]

module.exports = { deleteLbRouteExtension };