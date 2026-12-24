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

// [START bigquerystorage_v1_bigquerywrite_flush_rows]
'use strict';

const {BigQueryWriteClient} = require('@google-cloud/bigquery-storage');
const {status} = require('@grpc/grpc-js');

const client = new BigQueryWriteClient();

/**
 * Flushes rows to a BigQuery write stream up to the specified offset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} datasetId - The BigQuery dataset ID.
 * @param {string} tableId - The BigQuery table ID.
 * @param {string} streamId - The server-generated ID of the BUFFERED write stream to flush.
 * @param {string} offset - The ending offset of the flush operation. Rows before and including this offset are flushed.
 */
async function flushRows(projectId, datasetId, tableId, streamId, offset) {
  try {
    const writeStream = `projects/${projectId}/datasets/${datasetId}/tables/${tableId}/streams/${streamId}`;
    const request = {
      writeStream,
      offset: {value: offset},
    };

    const [response] = await client.flushRows(request);
    console.log(`Flushed rows successfully up to offset: ${response.offset}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Write stream not found (projectId=${projectId}, datasetId=${datasetId}, tableId=${tableId}, streamId=${streamId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, datasetId=${datasetId}, tableId=${tableId}, streamId=${streamId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, datasetId=${datasetId}, tableId=${tableId}, streamId=${streamId}, offset=${offset}): ${err.message}`);
    } else {
      console.error(`error: API error occurred (projectId=${projectId}, datasetId=${datasetId}, tableId=${tableId}, streamId=${streamId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { flushRows };
// [END bigquerystorage_v1_bigquerywrite_flush_rows]