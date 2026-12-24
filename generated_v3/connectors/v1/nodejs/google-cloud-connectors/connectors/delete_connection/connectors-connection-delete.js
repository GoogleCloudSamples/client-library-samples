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

// [START connectors_v1_connectors_connection_delete]
'use strict';

const {ConnectorsClient} = require('@google-cloud/connectors');
const {status} = require('@grpc/grpc-js');

const client = new ConnectorsClient();

/**
 * Deletes a connection.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} connectionId - The identifier of the connection to delete (for example, 'example-connection-id')
 */
async function deleteConnection(projectId, locationId, connectionId) {
  const name = `projects/${projectId}/locations/${locationId}/connections/${connectionId}`;

  try {
    // Initiates the deletion long-running operation
    const [operation] = await client.deleteConnection({name});

    // Waits for the operation to complete
    await operation.promise();

    console.log(`Deleted connection: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.log(`Connection not found: ${name}`);
    } else {
      throw err;
    }
  }
}

module.exports = {deleteConnection};
// [END connectors_v1_connectors_connection_delete]