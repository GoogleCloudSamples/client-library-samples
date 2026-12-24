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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_update]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const {BigtableInstanceAdminClient} = v2;
const client = new BigtableInstanceAdminClient();

/**
 * Updates a Bigtable materialized view.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} materializedViewId - The ID of the Bigtable materialized view to update.
 */
async function updateMaterializedView(projectId, instanceId, materializedViewId) {
  try {
    const materializedView = {
      name: `projects/${projectId}/instances/${instanceId}/materializedViews/${materializedViewId}`,
      deletionProtection: true,
    };
    const updateMask = {
      paths: ['deletion_protection'],
    };

    const [operation] = await client.updateMaterializedView({
      materializedView,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Updated materialized view: ${response.name}, deletionProtection: ${response.deletionProtection}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Materialized view not found (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update materialized view (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {updateMaterializedView};
// [END bigtable_v2_bigtableinstanceadmin_materializedview_update]