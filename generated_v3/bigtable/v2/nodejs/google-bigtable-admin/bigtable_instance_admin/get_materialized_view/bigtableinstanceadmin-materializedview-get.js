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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_get]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new v2.BigtableInstanceAdminClient();

/**
 * Retrieves a Bigtable materialized view by ID.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The ID of the Bigtable instance.
 * @param {string} materializedViewId - The ID of the materialized view to retrieve.
 */
async function getMaterializedView(projectId, instanceId, materializedViewId) {
  try {
    const name = `projects/${projectId}/instances/${instanceId}/materializedViews/${materializedViewId}`;

    // Retrieve the materialized view metadata from the Bigtable instance
    const [materializedView] = await client.getMaterializedView({name});

    console.log(`Materialized view name: ${materializedView.name}`);
    console.log(`Deletion protection: ${materializedView.deletionProtection}`);
    console.log(`Query: ${materializedView.query}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Materialized view not found (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied retrieving materialized view (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve materialized view (project=${projectId}, instance=${instanceId}, materializedView=${materializedViewId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getMaterializedView };
// [END bigtable_v2_bigtableinstanceadmin_materializedview_get]