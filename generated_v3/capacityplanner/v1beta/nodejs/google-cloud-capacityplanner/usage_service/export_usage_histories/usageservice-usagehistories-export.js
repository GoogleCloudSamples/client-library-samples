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

// [START capacityplanner_v1beta_usageservice_export_usage_histories]

const {UsageServiceClient} = require('@google-cloud/capacityplanner');
const {status} = require('@grpc/grpc-js');

const client = new UsageServiceClient();

/**
 * Use the exportUsageHistories method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} bucketId - The Google Cloud Storage bucket where the export results will be stored.
 */
async function exportUsageHistories(projectId, locationId, bucketId) {
  try {
    const resourceType = 'gce-vcpus';
    const outputConfig = {
      gcsDestination: {
        bucket: bucketId,
        object: 'usage_histories_export.csv',
      },
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      resourceType,
      outputConfig,
    };

    const [operation] = await client.exportUsageHistories(request);
    const [response] = await operation.promise();

    console.log('Export usage histories operation completed successfully.');
    if (response) {
      console.log(`Operation response: ${JSON.stringify(response)}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the specified parent resource and Cloud Storage bucket exist: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the caller has sufficient permissions to export usage histories: ${err.message}`
      );
    } else {
      console.error(
        `Error: ExportUsageHistories request failed for bucket ${bucketId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END capacityplanner_v1beta_usageservice_export_usage_histories]

module.exports = { exportUsageHistories };