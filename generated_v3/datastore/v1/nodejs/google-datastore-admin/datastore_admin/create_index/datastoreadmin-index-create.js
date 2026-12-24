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

// [START datastore_v1_datastoreadmin_index_create]
'use strict';

const {DatastoreAdminClient} = require('@google-cloud/datastore');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a composite index in Google Cloud Datastore.
 *
 * @param {string} projectId Google Cloud project ID hosting the Datastore database.
 */
async function createIndex(projectId) {
  const client = new DatastoreAdminClient();

  try {
    // Generate a unique kind name to prevent collisions with existing indexes
    const index = {
      projectId,
      kind: `Task_${Date.now()}`,
      ancestor: 'NONE',
      properties: [
        {
          name: 'created',
          direction: 'ASCENDING',
        },
        {
          name: 'priority',
          direction: 'DESCENDING',
        },
      ],
    };

    const request = {
      projectId,
      index,
    };

    // Initiate long-running operation to create the composite index
    const [operation] = await client.createIndex(request);
    const [response] = await operation.promise();

    console.log(`Index ID: ${response.indexId}`);
    console.log(`Ancestor: ${response.ancestor}`);
    console.log(`Kind: ${response.kind}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Index already exists in project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid index configuration in project ${projectId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create index in project ${projectId}: ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = {createIndex};
// [END datastore_v1_datastoreadmin_index_create]