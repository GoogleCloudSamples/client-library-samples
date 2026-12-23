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

// [START bigtable_v2_bigtabletableadmin_authorizedview_get]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new v2.BigtableTableAdminClient();

/**
 * Retrieves an AuthorizedView from a Cloud Bigtable table.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - ID of the Cloud Bigtable Instance (for example, 'example-instance-id').
 * @param {string} tableId - ID of the Cloud Bigtable Table (for example, 'example-table-id').
 * @param {string} authorizedViewId - The ID of the AuthorizedView to retrieve (for example, 'example-view-id').
 */
async function getAuthorizedView(projectId, instanceId, tableId, authorizedViewId) {
  try {
    const name = `projects/${projectId}/instances/${instanceId}/tables/${tableId}/authorizedViews/${authorizedViewId}`;
    const request = {
      name,
    };

    const [authorizedView] = await client.getAuthorizedView(request);
    console.log(`Retrieved authorized view: ${authorizedView.name}`);
    return authorizedView;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Authorized view not found (project=${projectId}, instance=${instanceId}, table=${tableId}, authorizedView=${authorizedViewId}): ${err.message}`
      );
    } else {
      console.error(
        `error: API error retrieving authorized view (project=${projectId}, instance=${instanceId}, table=${tableId}, authorizedView=${authorizedViewId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getAuthorizedView };
// [END bigtable_v2_bigtabletableadmin_authorizedview_get]