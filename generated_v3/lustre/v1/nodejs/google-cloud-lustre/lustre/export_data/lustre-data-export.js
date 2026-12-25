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

// [START lustre_v1_lustre_export_data]
'use strict';

const {LustreClient} = require('@google-cloud/lustre');

const client = new LustreClient({fallback: true});

/**
 * Exports data from a Managed Lustre instance to Cloud Storage.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud zone where the Managed Lustre instance is located (for example, 'us-central1-a').
 * @param {string} instanceId - The ID of the Managed Lustre instance (for example, 'example-instance-id').
 * @param {string} [bucketName='example-bucket'] - The destination Cloud Storage bucket name.
 */
async function exportData(
  projectId,
  locationId,
  instanceId,
  bucketName = 'example-bucket'
) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const gcsPath = {
      uri: `gs://${bucketName}/export/`,
    };

    const request = {
      name,
      gcsPath,
    };

    // Initiate the long-running export data operation
    const [operation] = await client.exportData(request);

    // Wait for the export operation to complete
    const [response] = await operation.promise();

    console.log(`Export data operation completed for instance: ${name}`);
    console.log(`Destination URI: ${gcsPath.uri}`);
    console.log(`Operation response: ${JSON.stringify(response)}`);
  } catch (err) {
    console.error(
      `error: Failed to export data for instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {exportData};
// [END lustre_v1_lustre_export_data]
