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

// [START documentai_v1beta3_documentservice_dataset_update]

const {DocumentServiceClient} = require('@google-cloud/documentai').v1beta3;
const {status} = require('@grpc/grpc-js');

/**
 * Updates the dataset configuration for an existing Document AI processor.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} processorId - The ID of the Document AI processor.
 */
async function updateDataset(projectId, locationId, processorId) {
  // Construct the regional client based on location.
  const client = new DocumentServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const dataset = {
      name: `projects/${projectId}/locations/${locationId}/processors/${processorId}/dataset`,
      unmanagedDatasetConfig: {},
    };
    const updateMask = {
      paths: ['unmanaged_dataset_config'],
    };

    const [operation] = await client.updateDataset({
      dataset,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Dataset updated: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the arguments are valid and properly formatted: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDataset request failed for processor ${processorId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END documentai_v1beta3_documentservice_dataset_update]

module.exports = { updateDataset };