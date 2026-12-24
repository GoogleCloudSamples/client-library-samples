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

// [START bigquerymigration_v2alpha_migrationservice_start_migration_workflow]
'use strict';

const {v2alpha} = require('@google-cloud/bigquery-migration');
const {status} = require('@grpc/grpc-js');

const client = new v2alpha.MigrationServiceClient();

/**
 * Use the startMigrationWorkflow method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery Migration location (for example, 'us').
 * @param {string} workflowId - The ID of the migration workflow to start.
 */
async function startMigrationWorkflow(projectId, locationId, workflowId) {
  try {
    const name = client.migrationWorkflowPath(
      projectId,
      locationId,
      workflowId
    );

    const request = {
      name,
    };

    await client.startMigrationWorkflow(request);
    console.log(`Started migration workflow: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: migration workflow not found (projectId=${projectId}, locationId=${locationId}, workflowId=${workflowId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: migration workflow not in a valid state to start (projectId=${projectId}, locationId=${locationId}, workflowId=${workflowId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to start migration workflow (projectId=${projectId}, locationId=${locationId}, workflowId=${workflowId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { startMigrationWorkflow };
// [END bigquerymigration_v2alpha_migrationservice_start_migration_workflow]