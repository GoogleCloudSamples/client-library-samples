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

// [START bigquerymigration_v2_migrationservice_migrationsubtasks_list]
'use strict';

const {MigrationServiceClient} = require('@google-cloud/bigquery-migration');
const {status} = require('@grpc/grpc-js');

const client = new MigrationServiceClient();

/**
 * Lists migration subtasks for a specific migration workflow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or multi-region (for example, 'us') where the migration workflow is located.
 * @param {string} workflowId - The server-generated ID of the migration workflow.
 */
async function listMigrationSubtasks(projectId, locationId, workflowId) {
  try {
    const parent = client.migrationWorkflowPath(projectId, locationId, workflowId);

    const request = {
      parent,
    };

    const [subtasks] = await client.listMigrationSubtasks(request);

    console.log(`Subtasks for workflow ${workflowId}:`);
    for (const subtask of subtasks) {
      console.log(`- Subtask: ${subtask.name}`);
      console.log(`  State: ${subtask.state}`);
      console.log(`  Type: ${subtask.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: workflow not found (project=${projectId}, location=${locationId}, workflow=${workflowId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, workflow=${workflowId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: RPC error ${err.code} (project=${projectId}, location=${locationId}, workflow=${workflowId}): ${err.message}`);
    } else {
      console.error(`error: failed to list migration subtasks (project=${projectId}, location=${locationId}, workflow=${workflowId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listMigrationSubtasks };
// [END bigquerymigration_v2_migrationservice_migrationsubtasks_list]