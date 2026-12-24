// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START configdelivery_v1beta_configdelivery_releases_list]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1beta"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1beta/configdeliverypb"
	"google.golang.org/api/iterator"
)

// listReleases retrieves and lists all releases for a given resource bundle.
func listReleases(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s", projectID, locationID, resourceBundleID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.ListReleasesRequest{
		Parent: parent,
	}

	it := client.ListReleases(ctx, req)
	for {
		release, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListReleases failed: %w", err)
		}
		fmt.Fprintf(w, "Release: %s (Version: %s, Lifecycle: %s)\n", release.GetName(), release.GetVersion(), release.GetLifecycle())
	}

	return nil
}

// [END configdelivery_v1beta_configdelivery_releases_list]