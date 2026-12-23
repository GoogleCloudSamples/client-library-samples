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

// [START alloydb_v1beta_alloydbadmin_import_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Imports data from a Cloud Storage file into an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster.
 * @param {string} gcsUri - The path to the file in Cloud Storage where the source file for import is stored, in the format 'gs://bucketName/fileName'.
 */
async function importCluster(projectId, locationId, clusterId, gcsUri) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
  try {
    const request = {
      name,
      gcsUri,
      database: 'postgres',
      sqlImportOptions: {},
    };

    // Start the import cluster long-running operation
    const [operation] = await client.importCluster(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Cluster imported successfully: ${name}`);
    console.log(`Bytes Downloaded: ${response.bytesDownloaded}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (project=${projectId}, location=${locationId}, cluster=${clusterId}, gcsUri=${gcsUri}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, cluster=${clusterId}, gcsUri=${gcsUri}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error code ${err.code} (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { importCluster };
// [END alloydb_v1beta_alloydbadmin_import_cluster]