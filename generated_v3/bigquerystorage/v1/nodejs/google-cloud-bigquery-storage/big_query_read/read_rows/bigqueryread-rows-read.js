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

// [START bigquerystorage_v1_bigqueryread_read_rows]
'use strict';

const {BigQueryReadClient} = require('@google-cloud/bigquery-storage');
const {status} = require('@grpc/grpc-js');

const client = new BigQueryReadClient();

/**
 * Use the readRows method
 *
 * @param {string} projectId - Caller-specified Google Cloud project ID that owns the BigQuery read session.
 * @param {string} locationId - The Google Cloud region or multi-region of the BigQuery read session (for example, 'us' or 'us-central1').
 * @param {string} sessionId - Server-generated identifier of the BigQuery read session, obtained from the ReadSession returned by CreateReadSession.
 * @param {string} streamId - Server-generated identifier of the read stream within the read session, obtained from the streams collection in the ReadSession.
 */
async function readRows(projectId, locationId, sessionId, streamId) {
  try {
    const readStream = `projects/${projectId}/locations/${locationId}/sessions/${sessionId}/streams/${streamId}`;
    const request = {
      readStream,
    };

    const stream = client.readRows(request);
    let totalRowCount = 0;

    for await (const response of stream) {
      const rowCount = Number(response.rowCount) || 0;
      totalRowCount += rowCount;
      console.log(`Received row batch with ${rowCount} rows.`);
    }

    console.log(`Stream reading complete. Total rows received: ${totalRowCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Read stream not found for project ${projectId}, location ${locationId}, session ${sessionId}, stream ${streamId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing read stream for project ${projectId}, location ${locationId}, session ${sessionId}, stream ${streamId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project ${projectId}, location ${locationId}, session ${sessionId}, stream ${streamId}: ${err.message}`);
    } else {
      console.error(`error: Unexpected gRPC error for project ${projectId}, location ${locationId}, session ${sessionId}, stream ${streamId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { readRows };
// [END bigquerystorage_v1_bigqueryread_read_rows]