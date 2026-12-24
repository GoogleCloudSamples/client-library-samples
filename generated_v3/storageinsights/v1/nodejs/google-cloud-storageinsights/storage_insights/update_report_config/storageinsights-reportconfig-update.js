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

// [START storageinsights_v1_storageinsights_reportconfig_update]

const {StorageInsightsClient} = require('@google-cloud/storageinsights');
const {status} = require('@grpc/grpc-js');

const client = new StorageInsightsClient();

/**
 * Use the updateReportConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region where the report configuration is located.
 * @param {string} reportConfigId - The identifier of the report configuration to update.
 */
async function updateReportConfig(projectId, locationId, reportConfigId) {
  try {
    const reportConfig = {
      name: `projects/${projectId}/locations/${locationId}/reportConfigs/${reportConfigId}`,
      displayName: 'Updated Report Config',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateReportConfig({
      reportConfig,
      updateMask,
    });

    console.log(`Updated report config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateReportConfig request failed for report config ${reportConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END storageinsights_v1_storageinsights_reportconfig_update]

module.exports = { updateReportConfig };