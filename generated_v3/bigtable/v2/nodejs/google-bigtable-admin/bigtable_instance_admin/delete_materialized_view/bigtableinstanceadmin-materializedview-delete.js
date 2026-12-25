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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_delete]
'use strict';

const {v2} = require('@google-cloud/bigtable');

const client = new v2.BigtableInstanceAdminClient();

/**
 * Use the deleteMaterializedView method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The ID of the Bigtable instance containing the materialized view.
 * @param {string} materializedViewId - The ID of the materialized view to delete.
 */
async function deleteMaterializedView(projectId, instanceId, materializedViewId) {
  try {
    const name = `projects/${projectId}/instances/${instanceId}/materializedViews/${materializedViewId}`;

    await client.deleteMaterializedView({
      name,
    });

    console.log(`Deleted materialized view: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete materialized view (projectId=${projectId}, instanceId=${instanceId}, materializedViewId=${materializedViewId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteMaterializedView };
// [END bigtable_v2_bigtableinstanceadmin_materializedview_delete]