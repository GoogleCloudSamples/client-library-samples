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

// [START alloydb_v1beta_alloydbadmin_export_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Exports data from an AlloyDB cluster to a Cloud Storage bucket in SQL format.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster to export.
 * @param {string} [bucketName] - The Cloud Storage bucket name for the export destination.
 */
async function exportCluster(projectId, locationId, clusterId, bucketName = 'example-bucket') {
  try {
    const gcsDestination = {
      uri: `gs://${bucketName}/export.sql`,
    };
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const database = 'postgres';
    const sqlExportOptions = {};

    const request = {
      name,
      database,
      gcsDestination,
      sqlExportOptions,
    };

    const [operation] = await client.exportCluster(request);
    console.log(`Export cluster operation started: ${operation.name}`);

    const [response] = await operation.promise();
    console.log(`Cluster ID: ${clusterId}`);
    console.log(`GCS Destination URI: ${response?.gcsDestination?.uri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster or bucket not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, bucket=${bucketName}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, cluster=${clusterId}, bucket=${bucketName}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: exportCluster failed with code ${err.code} (project=${projectId}, location=${locationId}, cluster=${clusterId}, bucket=${bucketName}): ${err.message}`);
    } else {
      console.error(`error: unexpected error during exportCluster (project=${projectId}, location=${locationId}, cluster=${clusterId}, bucket=${bucketName}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { exportCluster };
// [END alloydb_v1beta_alloydbadmin_export_cluster]