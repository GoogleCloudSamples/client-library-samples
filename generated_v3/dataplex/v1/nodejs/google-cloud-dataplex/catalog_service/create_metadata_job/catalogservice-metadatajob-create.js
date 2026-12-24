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

// [START dataplex_v1_catalogservice_metadatajob_create]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the createMetadataJob method
 *
 * @param {string} locationId - The Google Cloud region where the metadata job and entry group are located (for example, 'us-central1').
 * @param {string} metadataJobId - The caller-chosen identifier to assign to the metadata job. If omitted, the service generates an identifier.
 * @param {string} entryGroupId - The identifier of the Dataplex EntryGroup to include in the metadata job scope.
 * @param {string} gcsOutputUri - The Cloud Storage URI where exported metadata will be saved, formatted as 'gs://bucket-name/'.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createMetadataJob(locationId, metadataJobId, entryGroupId, gcsOutputUri, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const scope = {
      entryGroups: [
        `projects/${projectId}/locations/${locationId}/entryGroups/${entryGroupId}`,
      ],
    };
    const exportSpec = {
      outputPath: gcsOutputUri,
      scope,
    };
    const metadataJob = {
      type: 'EXPORT',
      exportSpec,
    };

    const [operation] = await client.createMetadataJob({
      parent,
      metadataJobId,
      metadataJob,
    });

    const [response] = await operation.promise();
    console.log(`Created metadata job: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the ID is not already in use and choose a unique value: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: createMetadataJob failed for metadata job ${metadataJobId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_metadatajob_create]

module.exports = { createMetadataJob };