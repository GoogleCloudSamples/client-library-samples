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

// [START storageinsights_v1_storageinsights_datasetconfig_create]
'use strict';

const {StorageInsightsClient} = require('@google-cloud/storageinsights');
const {status} = require('@grpc/grpc-js');

const client = new StorageInsightsClient();

/**
 * Creates a dataset configuration in Storage Insights.
 *
 * @param {string} datasetConfigId - Caller-specified ID of the dataset configuration (for example, 'example_dataset_config'). The value must not contain hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1' or 'global').
 * @param {string|number} projectNumber - The Google Cloud project number to include as the source project.
 */
async function createDatasetConfig(datasetConfigId, projectId, locationId, projectNumber) {
  try {
    const parent = client.locationPath(projectId, locationId);

    const datasetConfig = {
      description: 'Example dataset configuration',
      retentionPeriodDays: 30,
      identity: {
        type: 'IDENTITY_TYPE_PER_CONFIG',
      },
      sourceProjects: {
        projectNumbers: [Number(projectNumber)],
      },
    };

    const request = {
      parent,
      datasetConfigId,
      datasetConfig,
    };

    // Initiate the long-running operation to create the dataset configuration.
    const [operation] = await client.createDatasetConfig(request);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Dataset configuration created successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Dataset configuration already exists (projectId=${projectId}, locationId=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    } else {
      console.error(`error: Failed to create dataset configuration (projectId=${projectId}, locationId=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDatasetConfig };
// [END storageinsights_v1_storageinsights_datasetconfig_create]