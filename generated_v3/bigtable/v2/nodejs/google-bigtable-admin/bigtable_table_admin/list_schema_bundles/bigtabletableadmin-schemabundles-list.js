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

// [START bigtable_v2_bigtabletableadmin_schemabundles_list]

const {BigtableTableAdminClient} = require('@google-cloud/bigtable').v2;
const {status} = require('@grpc/grpc-js');

const client = new BigtableTableAdminClient();

/**
 * Lists schema bundles for a Cloud Bigtable table.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The ID of the Bigtable instance.
 * @param {string} tableId - The ID of the Bigtable table.
 */
async function listSchemaBundles(projectId, instanceId, tableId) {
  try {
    const parent = `projects/${projectId}/instances/${instanceId}/tables/${tableId}`;

    const request = {
      parent,
    };

    const [schemaBundles] = await client.listSchemaBundles(request);

    if (!schemaBundles || schemaBundles.length === 0) {
      console.log(`No schema bundles found for table ${tableId}.`);
      return;
    }

    for (const schemaBundle of schemaBundles) {
      console.log(`Schema bundle: ${schemaBundle.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the table exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSchemaBundles request failed for table ${tableId} in instance ${instanceId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigtable_v2_bigtabletableadmin_schemabundles_list]

module.exports = {listSchemaBundles};