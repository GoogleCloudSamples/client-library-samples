# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START discoveryengine_v1alpha_samplequeryservice_samplequeries_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SampleQueryServiceClient()


def list_sample_queries(
    project_id: str, location_id: str, sample_query_set_id: str
) -> None:
    """Lists sample queries in a sample query set.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global').
        sample_query_set_id: The ID of the sample query set (for example, 'example-sample-query-set').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/sampleQuerySets/{sample_query_set_id}"
    )

    request = discoveryengine_v1alpha.ListSampleQueriesRequest(
        parent=parent,
    )

    try:
        response = client.list_sample_queries(request=request)
        for sample_query in response:
            print(f"Sample Query: {sample_query.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list sample queries for project_id={project_id}, "
            f"location_id={location_id}, sample_query_set_id={sample_query_set_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_samplequeryservice_samplequeries_list]