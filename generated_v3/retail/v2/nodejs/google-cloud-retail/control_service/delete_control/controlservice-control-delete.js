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

// [START retail_v2_controlservice_control_delete]

const {ControlServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ControlServiceClient();

/**
 * Use the deleteControl method
 *
 * @param {string} locationId - The Google Cloud location where the catalog is hosted (typically 'global').
 * @param {string} catalogId - The ID of the catalog, typically 'default_catalog'.
 * @param {string} controlId - The ID of the Control to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteControl(locationId, catalogId, controlId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/controls/${controlId}`;
    await client.deleteControl({name});
    console.log(`Deleted control: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteControl request failed for control ${controlId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END retail_v2_controlservice_control_delete]

module.exports = { deleteControl };