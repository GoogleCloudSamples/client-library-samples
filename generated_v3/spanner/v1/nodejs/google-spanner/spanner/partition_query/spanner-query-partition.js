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

'use strict';

// [START spanner_v1_spanner_partition_query]

const {SpannerClient} = require('@google-cloud/spanner-api');
const {status} = require('@grpc/grpc-js');

const client = new SpannerClient();

/**
 * Partitions a query against a Cloud Spanner database.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The caller-assigned identifier of the Cloud Spanner instance.
 * @param {string} databaseId - The caller-assigned identifier of the Cloud Spanner database.
 * @param {string} sessionId - The server-generated identifier of the Cloud Spanner session, obtained from an active session.
 */
async function partitionQuery(projectId, instanceId, databaseId, sessionId) {
  try {
    const sql = 'SELECT SingerId, FirstName, LastName FROM Singers';
    const session = `projects/${projectId}/instances/${instanceId}/databases/${databaseId}/sessions/${sessionId}`;

    const transaction = {
      begin: {
        readOnly: {},
      },
    };

    const request = {
      session,
      sql,
      transaction,
    };

    const [response] = await client.partitionQuery(request);

    const partitions = response.partitions || [];
    console.log(`Partitions created: ${partitions.length}`);
    for (const partition of partitions) {
      console.log(`Partition token: ${partition.partitionToken}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: PartitionQuery failed for session ${sessionId} in database ${databaseId} on instance ${instanceId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END spanner_v1_spanner_partition_query]

module.exports = {partitionQuery};