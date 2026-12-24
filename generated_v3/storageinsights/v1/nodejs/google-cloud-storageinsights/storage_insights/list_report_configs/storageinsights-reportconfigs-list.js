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

// [START storageinsights_v1_storageinsights_reportconfigs_list]
'use strict';

const {StorageInsightsClient} = require('@google-cloud/storageinsights');
const {status} = require('@grpc/grpc-js');

const client = new StorageInsightsClient();

/**
 * Lists Storage Insights report configurations for a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the report configs are located (for example, 'us-central1').
 */
async function listReportConfigs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [reportConfigs] = await client.listReportConfigs(request);
    console.log(`Retrieved ${reportConfigs.length} report configuration(s) for ${parent}:`);
    for (const reportConfig of reportConfigs) {
      console.log(`- Name: ${reportConfig.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project ${projectId} in location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project ${projectId} in location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to list report configs for project ${projectId} in location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listReportConfigs };
// [END storageinsights_v1_storageinsights_reportconfigs_list]