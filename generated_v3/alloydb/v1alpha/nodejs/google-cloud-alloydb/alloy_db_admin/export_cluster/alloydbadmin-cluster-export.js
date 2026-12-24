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

// [START alloydb_v1alpha_alloydbadmin_export_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Exports data from an AlloyDB cluster to a Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster to export.
 */
async function exportCluster(projectId, locationId, clusterId) {
  try {
    const gcsDestination = {
      uri: `gs://${projectId}-alloydb-export/export.sql`,
    };
    const database = 'postgres';
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const sqlExportOptions = {};

    const request = {
      name,
      database,
      gcsDestination,
      sqlExportOptions,
    };

    // Initiate the export cluster long-running operation.
    const [operation] = await client.exportCluster(request);
    console.log(`Export cluster operation started: ${operation.name}`);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Cluster export completed: ${response.gcsDestination?.uri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster or bucket not found for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied during export for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else {
      console.error(`error: Failed to export cluster for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportCluster };
// [END alloydb_v1alpha_alloydbadmin_export_cluster]