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

// [START generativelanguage_v1beta_generativeservice_batch_embed_contents]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Use the batchEmbedContents method
 *
 * @param {string} modelId - The ID of the embedding model to use, or read from a ListModels response.
 */
async function batchEmbedContents(modelId) {
  try {
    const model = `models/${modelId}`;
    const requests = [
      {
        model,
        content: {
          parts: [{text: 'The quick brown fox jumps over the lazy dog.'}],
        },
      },
      {
        model,
        content: {
          parts: [{text: 'Natural language processing with generative models.'}],
        },
      },
    ];

    const [response] = await client.batchEmbedContents({
      model,
      requests,
    });

    for (const [index, embedding] of response.embeddings.entries()) {
      console.log(
        `Embedding ${index + 1} generated with ${embedding.values.length} values.`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: BatchEmbedContents request failed for model ${modelId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1beta_generativeservice_batch_embed_contents]

module.exports = { batchEmbedContents };