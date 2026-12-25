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

// [START bigtable_v2_bigtabletableadmin_authorizedviews_list]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new v2.BigtableTableAdminClient();

/**
 * Lists authorized views for a Cloud Bigtable table.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} tableId - ID of the Table (for example, 'example-table-id')
 */
async function listAuthorizedViews(projectId, instanceId, tableId) {
  try {
    const parent = `projects/${projectId}/instances/${instanceId}/tables/${tableId}`;

    const request = {
      parent,
    };

    const [authorizedViews] = await client.listAuthorizedViews(request);

    console.log(`Authorized views for table ${tableId}:`);
    for (const view of authorizedViews) {
      console.log(`- ${view.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: table not found for project ${projectId}, instance ${instanceId}, table ${tableId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing project ${projectId}, instance ${instanceId}, table ${tableId}: ${err.message}`);
    } else {
      console.error(`error: failed to list authorized views for project ${projectId}, instance ${instanceId}, table ${tableId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAuthorizedViews };
// [END bigtable_v2_bigtabletableadmin_authorizedviews_list]