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

// [START bigtable_v2_bigtabletableadmin_authorizedview_update]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new v2.BigtableTableAdminClient();

/**
 * Use the updateAuthorizedView method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} tableId - ID of the Table (for example, 'example-table-id')
 * @param {string} authorizedViewId - ID of the AuthorizedView (for example, 'example-authorized-view-id')
 */
async function updateAuthorizedView(projectId, instanceId, tableId, authorizedViewId) {
  try {
    const authorizedView = {
      name: `projects/${projectId}/instances/${instanceId}/tables/${tableId}/authorizedViews/${authorizedViewId}`,
      deletionProtection: true,
    };
    const updateMask = {
      paths: ['deletion_protection'],
    };

    const [operation] = await client.updateAuthorizedView({
      authorizedView,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated authorized view: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Authorized view not found (projectId=${projectId}, instanceId=${instanceId}, tableId=${tableId}, authorizedViewId=${authorizedViewId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Operation failed precondition (projectId=${projectId}, instanceId=${instanceId}, tableId=${tableId}, authorizedViewId=${authorizedViewId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update authorized view (projectId=${projectId}, instanceId=${instanceId}, tableId=${tableId}, authorizedViewId=${authorizedViewId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateAuthorizedView };
// [END bigtable_v2_bigtabletableadmin_authorizedview_update]