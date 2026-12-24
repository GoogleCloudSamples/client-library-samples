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

// [START networkconnectivity_v1alpha1_hubservice_spoke_update]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');

const client = new HubServiceClient();

/**
 * Updates the description of a Network Connectivity Center spoke.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the Spoke resource.
 * @param {string} spokeId - The ID of the Spoke resource to update.
 */
async function updateSpoke(projectId, locationId, spokeId) {
  try {
    const spoke = {
      name: `projects/${projectId}/locations/${locationId}/spokes/${spokeId}`,
      description: 'Updated spoke description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      spoke,
      updateMask,
    };

    // UpdateSpoke returns a long-running operation
    const [operation] = await client.updateSpoke(request);
    const [response] = await operation.promise();

    console.log(`Updated spoke: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: Failed to update spoke ${spokeId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSpoke };
// [END networkconnectivity_v1alpha1_hubservice_spoke_update]