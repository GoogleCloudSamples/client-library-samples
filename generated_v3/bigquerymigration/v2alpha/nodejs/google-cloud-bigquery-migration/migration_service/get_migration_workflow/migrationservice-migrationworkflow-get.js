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

// [START bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]
'use strict';

const {MigrationServiceClient} = require('@google-cloud/bigquery-migration');
const {status} = require('@grpc/grpc-js');

const client = new MigrationServiceClient();

/**
 * Use the getMigrationWorkflow method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 * @param {string} workflowId - The server-generated ID of the migration workflow.
 */
async function getMigrationWorkflow(projectId, locationId, workflowId) {
  const name = `projects/${projectId}/locations/${locationId}/workflows/${workflowId}`;

  try {
    const request = {
      name,
    };

    const [workflow] = await client.getMigrationWorkflow(request);

    console.log(`Workflow Name: ${workflow.name}`);
    console.log(`Workflow State: ${workflow.state}`);
    console.log(`Create Time: ${workflow.createTime ? workflow.createTime.seconds : 'N/A'}`);
    return workflow;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Migration workflow not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing migration workflow: ${name}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getMigrationWorkflow };
// [END bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]