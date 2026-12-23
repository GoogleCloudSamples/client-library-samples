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

// [START alloydb_v1_alloydbadmin_export_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Exports an AlloyDB cluster database to Google Cloud Storage in SQL format.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster to export.
 * @param {string} bucketName - The Cloud Storage bucket name for the exported file.
 */
async function exportCluster(projectId, locationId, clusterId, bucketName) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);
    const gcsDestination = {
      uri: `gs://${bucketName}/export.sql`,
    };
    const database = 'postgres';
    const sqlExportOptions = {};

    const request = {
      name,
      gcsDestination,
      database,
      sqlExportOptions,
    };

    // Wait for the long-running export operation to complete.
    const [operation] = await client.exportCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster ID: ${clusterId}`);
    if (response.gcsDestination && response.gcsDestination.uri) {
      console.log(`GCS Destination URI: ${response.gcsDestination.uri}`);
    }
  } catch (err) {
    console.error(
      `error: exportCluster failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, bucketName=${bucketName}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {exportCluster};
// [END alloydb_v1_alloydbadmin_export_cluster]