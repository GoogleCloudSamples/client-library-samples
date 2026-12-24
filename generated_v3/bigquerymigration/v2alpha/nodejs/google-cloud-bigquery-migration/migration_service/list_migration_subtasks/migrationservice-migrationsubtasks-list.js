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

// [START bigquerymigration_v2alpha_migrationservice_migrationsubtasks_list]
'use strict';

const {MigrationServiceClient} = require('@google-cloud/bigquery-migration');
const {status} = require('@grpc/grpc-js');

const client = new MigrationServiceClient();

/**
 * Lists migration subtasks for a migration workflow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the migration workflow (for example, 'us', 'us-central1').
 * @param {string} workflowId - The server-generated ID of the migration workflow.
 */
async function listMigrationSubtasks(projectId, locationId, workflowId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/workflows/${workflowId}`;

    const request = {
      parent,
    };

    const [subtasks] = await client.listMigrationSubtasks(request);

    if (subtasks.length === 0) {
      console.log('No migration subtasks found.');
      return;
    }

    for (const subtask of subtasks) {
      console.log(`Subtask name: ${subtask.name}`);
      console.log(`Subtask state: ${subtask.state}`);
      console.log(`Subtask type: ${subtask.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Workflow not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Error listing migration subtasks: ${err.message}`);
    }
  }
}

module.exports = { listMigrationSubtasks };
// [END bigquerymigration_v2alpha_migrationservice_migrationsubtasks_list]