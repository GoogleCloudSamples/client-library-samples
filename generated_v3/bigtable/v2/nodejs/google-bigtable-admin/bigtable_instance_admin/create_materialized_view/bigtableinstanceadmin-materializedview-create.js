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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_create]
'use strict';

const {v2} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new v2.BigtableInstanceAdminClient();

/**
 * Use the createMaterializedView method.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The ID of the Bigtable instance to host the materialized view (for example, 'example-instance-id').
 * @param {string} materializedViewId - Caller-chosen ID for the new materialized view (for example, 'example-materialized-view').
 */
async function createMaterializedView(projectId, instanceId, materializedViewId) {
  try {
    const parent = `projects/${projectId}/instances/${instanceId}`;
    const materializedView = {
      query: 'SELECT _key, col FROM example_table ORDER BY _key',
    };

    const request = {
      parent,
      materializedViewId,
      materializedView,
    };

    // Create the materialized view and wait for the operation to complete
    const [operation] = await client.createMaterializedView(request);
    const [response] = await operation.promise();

    console.log(`Materialized view created successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: materialized view already exists (projectId=${projectId}, instanceId=${instanceId}, materializedViewId=${materializedViewId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: instance or parent resource not found (projectId=${projectId}, instanceId=${instanceId}, materializedViewId=${materializedViewId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided (projectId=${projectId}, instanceId=${instanceId}, materializedViewId=${materializedViewId}): ${err.message}`);
    } else {
      console.error(`error: failed to create materialized view (projectId=${projectId}, instanceId=${instanceId}, materializedViewId=${materializedViewId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {createMaterializedView};
// [END bigtable_v2_bigtableinstanceadmin_materializedview_create]