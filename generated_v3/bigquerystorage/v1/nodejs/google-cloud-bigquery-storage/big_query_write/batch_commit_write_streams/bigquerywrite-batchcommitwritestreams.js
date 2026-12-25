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

// [START bigquerystorage_v1_bigquerywrite_batch_commit_write_streams]
'use strict';

const {BigQueryWriteClient} = require('@google-cloud/bigquery-storage');
const {status} = require('@grpc/grpc-js');

const client = new BigQueryWriteClient();

/**
 * Use the batchCommitWriteStreams method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} datasetId - The BigQuery dataset ID (for example, 'example-dataset-id'). Caller-chosen.
 * @param {string} tableId - The BigQuery table ID (for example, 'example-table-id'). Caller-chosen.
 * @param {string} writeStreams - The list of write stream resource names to commit atomically (for example, 'projects/example-project-id/datasets/example-dataset-id/tables/example-table-id/streams/example-stream-id'). Server-generated; obtain from CreateWriteStream.
 */
async function batchCommitWriteStreams(projectId, datasetId, tableId, writeStreams) {
  try {
    const parent = `projects/${projectId}/datasets/${datasetId}/tables/${tableId}`;
    const streamsToCommit = Array.isArray(writeStreams)
      ? writeStreams
      : [writeStreams];

    const request = {
      parent,
      writeStreams: streamsToCommit,
    };

    const [response] = await client.batchCommitWriteStreams(request);

    if (response.streamErrors && response.streamErrors.length > 0) {
      console.error('Encountered errors while committing streams:');
      for (const streamError of response.streamErrors) {
        console.error(`- Stream error: ${streamError.errorMessage}`);
      }
      return;
    }

    console.log(`Successfully committed write streams at ${JSON.stringify(response.commitTime)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Table or stream resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Failed precondition for stream commit: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Encountered error committing streams: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { batchCommitWriteStreams };
// [END bigquerystorage_v1_bigquerywrite_batch_commit_write_streams]