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

// [START retail_v2beta_controlservice_control_update]

const {ControlServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ControlServiceClient();

/**
 * Updates a Retail control display name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location for Retail resources, typically 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 * @param {string} controlId - The ID of the Retail control to update.
 */
async function updateControl(projectId, locationId, catalogId, controlId) {
  try {
    const control = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/controls/${controlId}`,
      displayName: 'Updated Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      control,
      updateMask,
    };

    const [response] = await client.updateControl(request);
    console.log(`Updated control: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateControl request failed for control ${controlId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_controlservice_control_update]

module.exports = { updateControl };