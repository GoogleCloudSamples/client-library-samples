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

// [START retail_v2_controlservice_control_create]

const {ControlServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ControlServiceClient();

/**
 * Creates a control in the specified catalog using ControlServiceClient.
 *
 * @param {string} locationId - The Google Cloud region or location for the catalog, typically 'global'.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 * @param {string} controlId - A caller-chosen identifier for the Control, which must be 4 to 63 characters long using lowercase letters, numbers, hyphens, and underscores (for example, 'sample-control-id').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createControl(locationId, catalogId, controlId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const condition = {
      queryTerms: [
        {
          value: 'shoes',
          fullMatch: true,
        },
      ],
    };

    const boostAction = {
      boost: 0.5,
      productsFilter: '(colorFamilies: ANY("Red"))',
    };

    const control = {
      displayName: 'Sample Search Control',
      solutionTypes: ['SOLUTION_TYPE_SEARCH'],
      searchSolutionUseCase: ['SEARCH_SOLUTION_USE_CASE_SEARCH'],
      rule: {
        condition,
        boostAction,
      },
    };

    const request = {
      parent,
      control,
      controlId,
    };

    const [response] = await client.createControl(request);
    console.log(`Created control: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the control ID is unique within the catalog: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent catalog exists and the path is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: createControl request failed for control ${controlId} in catalog ${catalogId} (location ${locationId}, project ${projectId}): ${err.message}`
    );
  }
}

// [END retail_v2_controlservice_control_create]

module.exports = { createControl };