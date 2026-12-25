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

// [START storageinsights_v1_storageinsights_datasetconfig_update]
'use strict';

const {StorageInsightsClient} = require('@google-cloud/storageinsights');
const {status} = require('@grpc/grpc-js');

const client = new StorageInsightsClient();

/**
 * Updates the description of an existing Storage Insights dataset configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) where the dataset configuration is located.
 * @param {string} datasetConfigId - The caller-chosen ID of the dataset configuration to update.
 */
async function updateDatasetConfig(projectId, locationId, datasetConfigId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const datasetConfig = {
      name: `projects/${projectId}/locations/${locationId}/datasetConfigs/${datasetConfigId}`,
      description: 'Updated dataset configuration description',
    };

    const [operation] = await client.updateDatasetConfig({
      updateMask,
      datasetConfig,
    });
    const [response] = await operation.promise();

    console.log(`Updated dataset config: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Dataset config not found (project=${projectId}, location=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (status ${err.code}, project=${projectId}, location=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (project=${projectId}, location=${locationId}, datasetConfigId=${datasetConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDatasetConfig };
// [END storageinsights_v1_storageinsights_datasetconfig_update]