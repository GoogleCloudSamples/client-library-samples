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

// [START cloudresourcemanager_v3_organizations_organizations_search]

import (
	"context"
	"fmt"
	"io"

	resourcemanager "cloud.google.com/go/resourcemanager/apiv3"
	resourcemanagerpb "cloud.google.com/go/resourcemanager/apiv3/resourcemanagerpb"
	"google.golang.org/api/iterator"
)

// searchOrganizations searches for organizations visible to the caller that match the query filter.
func searchOrganizations(ctx context.Context, w io.Writer, query string) error {
	client, err := resourcemanager.NewOrganizationsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating organizations client: %w", err)
	}
	defer client.Close()

	req := &resourcemanagerpb.SearchOrganizationsRequest{
		Query: query,
	}

	it := client.SearchOrganizations(ctx, req)
	var count int
	for {
		org, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("searching organizations with query %q: %w", query, err)
		}
		fmt.Fprintf(w, "Organization: %s\n", org.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No organizations found.")
	}

	return nil
}

// [END cloudresourcemanager_v3_organizations_organizations_search]