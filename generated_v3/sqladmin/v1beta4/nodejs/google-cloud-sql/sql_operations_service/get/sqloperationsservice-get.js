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

// [START sqladmin_v1beta4_sqloperationsservice_get]
'use strict';

const {SqlOperationsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlOperationsServiceClient({fallback: true});

/**
 * Retrieves the status and details of a Cloud SQL operation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} operationId - The server-generated ID of the Cloud SQL operation to retrieve.
 */
async function get(projectId, operationId) {
  try {
    const request = {
      project: projectId,
      operation: operationId,
    };

    // Retrieve details for the specified operation
    const [response] = await client.get(request);

    console.log(`Operation Name: ${response.name}`);
    console.log(`Status: ${response.status}`);
    console.log(`Operation Type: ${response.operationType}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Operation ${operationId} not found in project ${projectId}.`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing operation ${operationId} in project ${projectId}.`);
    } else {
      console.error(`API error retrieving operation: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1beta4_sqloperationsservice_get]