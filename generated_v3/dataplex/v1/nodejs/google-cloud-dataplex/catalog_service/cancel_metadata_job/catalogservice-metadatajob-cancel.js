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

// [START dataplex_v1_catalogservice_metadatajob_cancel]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the cancelMetadataJob method
 *
 * @param {string} locationId - The Google Cloud region where the metadata job is located.
 * @param {string} metadataJobId - The ID of the metadata job to cancel.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function cancelMetadataJob(locationId, metadataJobId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/metadataJobs/${metadataJobId}`;
    await client.cancelMetadataJob({name});
    console.log(`Cancelled metadata job: ${metadataJobId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CancelMetadataJob request failed for metadata job ${metadataJobId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_metadatajob_cancel]

module.exports = { cancelMetadataJob };