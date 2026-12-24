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

// [START composer_v1_environments_execute_airflow_command]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Use the executeAirflowCommand method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment resides, such as 'us-central1'.
 * @param {string} environmentId - The caller-chosen identifier of the Cloud Composer environment.
 * @param {string} command - The Airflow CLI command to execute, such as 'dags' or 'version'.
 * @param {string} subcommand - The Airflow CLI subcommand to execute, such as 'list' (optional depending on the command).
 */
async function executeAirflowCommand(projectId, locationId, environmentId, command, subcommand) {
  try {
    const environment = client.environmentPath(
      projectId,
      locationId,
      environmentId
    );

    const request = {
      environment,
      command,
    };

    if (subcommand) {
      request.subcommand = subcommand;
    }

    const [response] = await client.executeAirflowCommand(request);

    console.log(`Execution ID: ${response.executionId}`);
    console.log(`Pod: ${response.pod}`);
    console.log(`Pod namespace: ${response.podNamespace}`);

    if (response.error) {
      console.log(`Command execution error: ${response.error}`);
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Environment resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Environment is not in running state: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid command arguments provided: ${err.message}`);
    } else {
      console.error(`RPC execution failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { executeAirflowCommand };
// [END composer_v1_environments_execute_airflow_command]