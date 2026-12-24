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

// [START generativelanguage_v1_generativeservice_batch_embed_contents]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Use the batchEmbedContents method
 *
 * @param {string} modelId - The identifier of the embedding model, such as an embedding model returned by ListModels.
 */
async function batchEmbedContents(modelId) {
  try {
    const requests = [
      {
        model: `models/${modelId}`,
        content: {
          parts: [{text: 'What is the meaning of life?'}],
        },
      },
      {
        model: `models/${modelId}`,
        content: {
          parts: [{text: 'How does photosynthesis work?'}],
        },
      },
    ];
    const model = `models/${modelId}`;

    const [response] = await client.batchEmbedContents({
      model,
      requests,
    });

    console.log(`Generated ${response.embeddings ? response.embeddings.length : 0} embeddings.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: batchEmbedContents request failed for model ${modelId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1_generativeservice_batch_embed_contents]

module.exports = { batchEmbedContents };