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

// [START bigtable_v2_bigtabletableadmin_table_update]
'use strict';

const {BigtableTableAdminClient} = require('@google-cloud/bigtable').v2;
const {status} = require('@grpc/grpc-js');

const client = new BigtableTableAdminClient();

/**
 * Updates a Cloud Bigtable table.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The caller-chosen ID of the Cloud Bigtable instance.
 * @param {string} tableId - The caller-chosen ID of the Cloud Bigtable table.
 */
async function updateTable(projectId, instanceId, tableId) {
  try {
    const table = {
      name: client.tablePath(projectId, instanceId, tableId),
      deletionProtection: true,
    };
    const updateMask = {
      paths: ['deletion_protection'],
    };

    const [operation] = await client.updateTable({
      table,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Updated table: ${response.name}`);
    console.log(`Deletion protection enabled: ${response.deletionProtection}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: table not found (project=${projectId}, instance=${instanceId}, table=${tableId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, instance=${instanceId}, table=${tableId}): ${err.message}`);
    } else {
      console.error(`error: failed to update table (project=${projectId}, instance=${instanceId}, table=${tableId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateTable };
// [END bigtable_v2_bigtabletableadmin_table_update]