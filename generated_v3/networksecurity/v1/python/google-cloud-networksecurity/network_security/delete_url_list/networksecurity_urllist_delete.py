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

# [START networksecurity_v1_networksecurity_urllist_delete]
import sys

from google.api_core import exceptions
from google.cloud import network_security_v1

client = network_security_v1.NetworkSecurityClient()


def delete_url_list(project_id: str, location_id: str, url_list_id: str) -> None:
    """Deletes an existing URL list resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the UrlList is located (for example, 'us-central1').
        url_list_id: The identifier of the UrlList to delete (for example, 'sample-url-list').
    """
    name = f"projects/{project_id}/locations/{location_id}/urlLists/{url_list_id}"

    try:
        operation = client.delete_url_list(name=name)
        operation.result()
        print(f"Deleted URL list: {name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteUrlList request failed for URL list {url_list_id} in "
            f"project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_networksecurity_urllist_delete]