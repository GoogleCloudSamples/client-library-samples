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

// [START bigquerystorage_v1_bigqueryread_readsession_create]

const {BigQueryReadClient} = require('@google-cloud/bigquery-storage');
const {status} = require('@grpc/grpc-js');

const client = new BigQueryReadClient();

/**
 * Use the createReadSession method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} datasetId - The BigQuery dataset ID containing the table to read.
 * @param {string} tableId - The BigQuery table ID to read from.
 */
async function createReadSession(projectId, datasetId, tableId) {
  try {
    const parent = `projects/${projectId}`;
    const readSession = {
      table: `projects/${projectId}/datasets/${datasetId}/tables/${tableId}`,
      dataFormat: 'AVRO',
    };

    const [session] = await client.createReadSession({
      parent,
      readSession,
      maxStreamCount: 1,
    });

    console.log(`Created read session: ${session.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateReadSession request failed for table ${tableId} in dataset ${datasetId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END bigquerystorage_v1_bigqueryread_readsession_create]

module.exports = { createReadSession };