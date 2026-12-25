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

// [START alloydb_v1alpha_alloydbadmin_import_cluster]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Imports data from a Cloud Storage SQL file into an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the target AlloyDB cluster.
 * @param {string} gcsUri - The Google Cloud Storage URI of the source import file (for example, 'gs://example-bucket/data.sql').
 */
async function importCluster(projectId, locationId, clusterId, gcsUri) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
      gcsUri,
      database: 'postgres',
      sqlImportOptions: {},
    };

    // Initiate the long-running import operation
    const [operation] = await client.importCluster(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Cluster imported successfully: ${name}`);
    console.log(`Bytes downloaded: ${response.bytesDownloaded}`);
  } catch (err) {
    console.error(
      `error: importCluster failed for project=${projectId} location=${locationId} cluster=${clusterId} gcsUri=${gcsUri} code=${err.code || 'UNKNOWN'}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { importCluster };
// [END alloydb_v1alpha_alloydbadmin_import_cluster]