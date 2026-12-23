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

// [START bigtable_v2_bigtableinstanceadmin_logicalview_update]
'use strict';

const {v2: {BigtableInstanceAdminClient}} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new BigtableInstanceAdminClient();

/**
 * Use the updateLogicalView method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The ID of the Bigtable instance containing the logical view (for example, 'example-instance-id').
 * @param {string} logicalViewId - The ID of the logical view to update (for example, 'example-logical-view').
 */
async function updateLogicalView(projectId, instanceId, logicalViewId) {
  try {
    const logicalView = {
      name: `projects/${projectId}/instances/${instanceId}/logicalViews/${logicalViewId}`,
      deletionProtection: true,
    };
    const updateMask = {
      paths: ['deletion_protection'],
    };

    // UpdateLogicalView returns a long-running operation.
    const [operation] = await client.updateLogicalView({
      logicalView,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated logical view: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Logical view not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else if (err.code) {
      console.error(`API operation failed with code ${err.code}: ${err.message}`);
    } else {
      throw err;
    }
  }
}

module.exports = { updateLogicalView };
// [END bigtable_v2_bigtableinstanceadmin_logicalview_update]