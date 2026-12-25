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

// [START retail_v2beta_controlservice_control_get]

const {ControlServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ControlServiceClient();

/**
 * Use the getControl method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The ID of the catalog (for example, 'default_catalog').
 * @param {string} controlId - The ID of the control to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getControl(locationId, catalogId, controlId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/controls/${controlId}`;
    const request = {
      name,
    };

    const [response] = await client.getControl(request);

    console.log(`Control name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Solution type: ${response.solutionType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetControl request failed for control ${controlId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_controlservice_control_get]

module.exports = { getControl };