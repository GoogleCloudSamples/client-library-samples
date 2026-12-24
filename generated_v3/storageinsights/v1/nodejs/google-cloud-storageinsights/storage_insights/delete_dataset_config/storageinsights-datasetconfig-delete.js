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

// [START storageinsights_v1_storageinsights_datasetconfig_delete]
'use strict';

const {StorageInsightsClient} = require('@google-cloud/storageinsights');

const client = new StorageInsightsClient();

/**
 * Deletes a Storage Insights dataset configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) where the dataset configuration resides.
 * @param {string} datasetConfigId - The ID of the dataset configuration to delete. This is a caller-specified identifier without hyphens.
 */
async function deleteDatasetConfig(projectId, locationId, datasetConfigId) {
  try {
    const name = client.datasetConfigPath(
      projectId,
      locationId,
      datasetConfigId
    );

    // DeleteDatasetConfig initiates a long-running operation.
    const [operation] = await client.deleteDatasetConfig({name});
    await operation.promise();

    console.log(`Deleted dataset configuration: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete dataset configuration ${datasetConfigId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteDatasetConfig };
// [END storageinsights_v1_storageinsights_datasetconfig_delete]